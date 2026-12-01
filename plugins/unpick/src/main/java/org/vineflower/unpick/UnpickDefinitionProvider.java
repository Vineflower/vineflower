package org.vineflower.unpick;

import org.vineflower.unpick.parser.tree.UnpickV3Visitor;

public interface UnpickDefinitionProvider {
  String PROPERTY_NAME = "unpick:definition_provider";

  /// Supplies extra unpick definitions by adding them to `output`.
  void provide(UnpickV3Visitor output);
}
